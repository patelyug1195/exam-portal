import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class MaterialService {

  baseUrl = 'http://localhost:8080/material';

  constructor(private http: HttpClient) { }

  public uploadMaterial(formData: FormData): Observable<any> {
    return this.http.post(`${this.baseUrl}/upload`, formData);
  }

  public updateMaterial(materialId: number, formData: FormData): Observable<any> {
    return this.http.put(`${this.baseUrl}/update/${materialId}`, formData);
  }

  public getAllMaterials(): Observable<any> {
    return this.http.get(`${this.baseUrl}/`);
  }

  public getMaterialById(materialId: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/${materialId}`);
  }

  public deleteMaterial(materialId: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${materialId}`);
  }

  public downloadMaterial(materialId: number): Observable<Blob> {
    return this.http.get(`${this.baseUrl}/download/${materialId}`, {
      responseType: 'blob'
    });
  }

  public getDownloadUrl(materialId: number): string {
    return `${this.baseUrl}/download/${materialId}`;
  }
}
