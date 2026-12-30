import { Injectable } from '@angular/core';
import { DataSourceApi } from '@grafana/data';

@Injectable({
  providedIn: 'root'
})
export class GrafanaServiceService {

  constructor(private dataSourceApi:DataSourceApi) { }
}
