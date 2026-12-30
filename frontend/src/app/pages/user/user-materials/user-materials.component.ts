import { Component, OnInit } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MaterialService } from '../../../services/material.service';

@Component({
  selector: 'app-user-materials',
  templateUrl: './user-materials.component.html',
  styleUrls: ['./user-materials.component.css']
})
export class UserMaterialsComponent implements OnInit {

  materials: any[] = [];
  isLoading = true;
  downloadingId: number | null = null;

  constructor(
    private materialService: MaterialService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.loadMaterials();
  }

  loadMaterials() {
    this.isLoading = true;
    this.materialService.getAllMaterials().subscribe(
      (data: any) => {
        this.materials = data;
        this.isLoading = false;
      },
      (error) => {
        this.snackBar.open('Failed to load materials', 'Close', { duration: 3000 });
        this.isLoading = false;
      }
    );
  }

  downloadMaterial(material: any) {
    if (!material.fileName && !material.originalFileName) {
      this.snackBar.open('No file attached to this material', 'Close', { duration: 3000 });
      return;
    }

    this.downloadingId = material.materialId;
    this.materialService.downloadMaterial(material.materialId).subscribe(
      (data: Blob) => {
        this.downloadingId = null;
        const blob = new Blob([data], { type: material.fileType || 'application/octet-stream' });
        const downloadUrl = window.URL.createObjectURL(blob);
        const anchor = document.createElement('a');
        anchor.href = downloadUrl;
        anchor.download = material.originalFileName || material.fileName || 'material';
        document.body.appendChild(anchor);
        anchor.click();
        document.body.removeChild(anchor);
        window.URL.revokeObjectURL(downloadUrl);
        this.snackBar.open(`Downloading "${anchor.download}"`, 'Close', { duration: 2500 });
      },
      (error) => {
        this.downloadingId = null;
        this.snackBar.open('Failed to download material', 'Close', { duration: 3000 });
      }
    );
  }
}
