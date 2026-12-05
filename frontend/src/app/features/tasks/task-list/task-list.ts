import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { TaskService } from '../../../core/services/task';
import { Task } from '../../../core/models/task';
import { ProjectService } from '../../../core/services/project';
import { Project} from '../../../core/models/project';

@Component({
  imports: [CommonModule, ReactiveFormsModule],
  selector: 'app-task-list',
  styleUrl: './task-list.css',
  templateUrl: './task-list.html',
})
export class TaskList implements OnInit {
  tasks: Task[] = [];
  projects: Project[] = [];
  errorMessage: string = '';
  taskForm: FormGroup;
  isSubmitting = false;

  constructor(
    private taskService: TaskService,
    private projectService: ProjectService,
    private fb: FormBuilder,
    private cdr: ChangeDetectorRef
  ) {
    this.taskForm = this.fb.group({
      title: ['', Validators.required],
      description: [''],
      status: ['TODO', Validators.required],
      priority: ['MEDIUM', Validators.required],
      projectId: ['', Validators.required]
    })
  }

  ngOnInit(): void {
    this.loadTasks();
    this.loadProjects();
  }

  loadTasks() {
    this.taskService.getTasks().subscribe({
      next: (data) => {
        this.tasks = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.errorMessage = "Erreur de chargement : " + err.message;
        this.cdr.detectChanges();
      }
    });
  }

  loadProjects() {
    this.projectService.getProjects().subscribe({
      next: (data) => {
        this.projects = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error("Erreur chargement projets", err);
      }
    })
  }

  onSubmit() {
    if (this.taskForm.invalid) return;

    this.isSubmitting = true;

    this.taskService.createTask(this.taskForm.value).subscribe({
      next: (newTask) => {
        this.tasks.push(newTask);
        this.taskForm.reset({ status: 'TODO', priority: 'MEDIUM' });
        this.isSubmitting = false;
        this.cdr.detectChanges();
      },
      error: (err) => {
        this.errorMessage = "Erreur lors de la création : " + err.message;
        this.isSubmitting = false;
        this.cdr.detectChanges();
      }
    })
  }
}
