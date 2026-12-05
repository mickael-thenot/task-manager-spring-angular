import { Routes } from '@angular/router';
import { ProjectList } from './features/projects/project-list/project-list';
import { TaskList } from './features/tasks/task-list/task-list';

export const routes: Routes = [
  { path: '', redirectTo: 'projects', pathMatch: 'full' },
  { path: 'projects', component: ProjectList },
  { path: 'tasks', component: TaskList },
];
