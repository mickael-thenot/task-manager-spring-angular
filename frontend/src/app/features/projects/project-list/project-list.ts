import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProjectService } from '../../../core/services/project';
import { Project } from '../../../core/models/project';

@Component({
  imports: [CommonModule],
  selector: 'app-project-list',
  styleUrl: './project-list.css',
  templateUrl: './project-list.html',
})
export class ProjectList implements OnInit {
  projects: Project[] = [];
  errorMessage: string = '';

  constructor(
    private projectService: ProjectService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadProjects();
  }

  loadProjects() {
    this.projectService.getProjects().subscribe({
      next: (data) => {
        console.log("Données reçues :", data);
        this.projects = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error("Erreur :", err);
        this.errorMessage = "Erreur de chargement : " + err.message;
        this.cdr.detectChanges();
      }
    });
  }
}
