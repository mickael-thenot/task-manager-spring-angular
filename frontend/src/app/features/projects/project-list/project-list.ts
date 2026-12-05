import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ProjectService } from '../../../core/services/project';
import { Project } from '../../../core/models/project';

@Component({
  imports: [CommonModule, ReactiveFormsModule],
  selector: 'app-project-list',
  styleUrl: './project-list.css',
  templateUrl: './project-list.html',
})
export class ProjectList implements OnInit {
  projects: Project[] = [];
  errorMessage: string = '';
  projectForm: FormGroup;
  isSubmitting: boolean = false;

  constructor(
    private projectService: ProjectService,
    private cdr: ChangeDetectorRef,
    private fb: FormBuilder
  ) {
    this.projectForm = this.fb.group({
      name: ['', Validators.required],
      description: ['']
    });
  }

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

  onSubmit() {
    if (this.projectForm.invalid) return;

    this.isSubmitting = true;

    this.projectService.createProject(this.projectForm.value).subscribe({
      next: (newProject) => {
        this.projects.push(newProject);
        this.projectForm.reset();
        this.isSubmitting = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.errorMessage = "Erreur lors de la création : " + err.message;
        this.isSubmitting = false;
        this.cdr.detectChanges();
      }
    });
  }
}
