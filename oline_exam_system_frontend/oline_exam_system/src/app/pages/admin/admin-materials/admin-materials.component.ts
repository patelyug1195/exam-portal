import { Component, OnInit, ViewChild } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatTableDataSource } from '@angular/material/table';
import { MatPaginator } from '@angular/material/paginator';
import { MaterialService } from '../../../services/material.service';

@Component({
  selector: 'app-admin-materials',
  templateUrl: './admin-materials.component.html',
  styleUrls: ['./admin-materials.component.css']
})
export class AdminMaterialsComponent implements OnInit {

  materials: any[] = [];
  dataSource: any;
  displayedColumns: string[] = ['title', 'subjectName', 'description', 'file', 'uploadedBy', 'action'];

  showForm = false;
  isEditing = false;
  isSubmitting = false;

  selectedFile: File | null = null;
  currentFileName: string = '';

  materialForm: any = {
    materialId: null,
    title: '',
    description: '',
    subjectName: '',
    uploadedBy: ''
  };

  @ViewChild(MatPaginator) paginator!: MatPaginator;

  constructor(
    private materialService: MaterialService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.loadMaterials();
  }

  loadMaterials() {
    this.materialService.getAllMaterials().subscribe(
      (data: any) => {
        this.materials = data;
        this.dataSource = new MatTableDataSource(this.materials);
        this.dataSource.paginator = this.paginator;
      },
      (error) => {
        this.snackBar.open('Failed to load materials', 'Close', { duration: 3000 });
      }
    );
  }

  toggleForm() {
    this.showForm = !this.showForm;
    if (!this.showForm) {
      this.resetForm();
    }
  }

  resetForm() {
    this.materialForm = {
      materialId: null,
      title: '',
      description: '',
      subjectName: '',
      uploadedBy: ''
    };
    this.selectedFile = null;
    this.currentFileName = '';
    this.isEditing = false;
    this.isSubmitting = false;
  }

  onFileSelected(event: any) {
    const file: File = event.target.files[0];
    if (file) {
      this.selectedFile = file;
    }
  }

  removeSelectedFile() {
    this.selectedFile = null;
  }

  submitMaterial() {
    if (!this.materialForm.title || !this.materialForm.description) {
      this.snackBar.open('Title and Description are required', 'Close', { duration: 3000 });
      return;
    }

    if (!this.isEditing && !this.selectedFile) {
      this.snackBar.open('Please select a file to upload', 'Close', { duration: 3000 });
      return;
    }

    const formData = new FormData();
    formData.append('title', this.materialForm.title);
    formData.append('description', this.materialForm.description);
    formData.append('subjectName', this.materialForm.subjectName || '');
    formData.append('uploadedBy', this.materialForm.uploadedBy || '');

    if (this.selectedFile) {
      formData.append('file', this.selectedFile);
    }

    this.isSubmitting = true;

    if (this.isEditing) {
      this.materialService.updateMaterial(this.materialForm.materialId, formData).subscribe(
        () => {
          this.snackBar.open('Material updated successfully', 'Close', { duration: 3000 });
          this.loadMaterials();
          this.showForm = false;
          this.resetForm();
        },
        (error) => {
          this.isSubmitting = false;
          this.snackBar.open('Failed to update material', 'Close', { duration: 3000 });
        }
      );
    } else {
      this.materialService.uploadMaterial(formData).subscribe(
        () => {
          this.snackBar.open('Material uploaded successfully', 'Close', { duration: 3000 });
          this.loadMaterials();
          this.showForm = false;
          this.resetForm();
        },
        (error) => {
          this.isSubmitting = false;
          this.snackBar.open('Failed to upload material', 'Close', { duration: 3000 });
        }
      );
    }
  }

  editMaterial(material: any) {
    this.materialForm = {
      materialId: material.materialId,
      title: material.title,
      description: material.description,
      subjectName: material.subjectName,
      uploadedBy: material.uploadedBy
    };
    this.currentFileName = material.originalFileName || material.fileName || '';
    this.selectedFile = null;
    this.isEditing = true;
    this.showForm = true;
  }

  downloadMaterial(element: any) {
    if (!element.fileName && !element.originalFileName) {
      this.snackBar.open('No file attached to this material', 'Close', { duration: 3000 });
      return;
    }
    this.materialService.downloadMaterial(element.materialId).subscribe(
      (data: Blob) => {
        const blob = new Blob([data], { type: element.fileType || 'application/octet-stream' });
        const downloadUrl = window.URL.createObjectURL(blob);
        const anchor = document.createElement('a');
        anchor.href = downloadUrl;
        anchor.download = element.originalFileName || element.fileName || 'material';
        document.body.appendChild(anchor);
        anchor.click();
        document.body.removeChild(anchor);
        window.URL.revokeObjectURL(downloadUrl);
      },
      (error) => {
        this.snackBar.open('Failed to download file', 'Close', { duration: 3000 });
      }
    );
  }

  deleteMaterial(material: any) {
    if (confirm(`Are you sure you want to delete "${material.title}"?`)) {
      this.materialService.deleteMaterial(material.materialId).subscribe(
        () => {
          this.snackBar.open('Material deleted successfully', 'Close', { duration: 3000 });
          this.loadMaterials();
        },
        () => {
          this.snackBar.open('Failed to delete material', 'Close', { duration: 3000 });
        }
      );
    }
  }
}
