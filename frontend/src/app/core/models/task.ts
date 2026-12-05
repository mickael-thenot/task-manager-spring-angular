export interface Task {
  id: number;
  title: string;
  description: string;
  status: 'TODO' | 'IN_PROGRESS' | 'DONE';
  priority: 'LOW' | 'MEDIUM' | 'HIGH';
  projectId: number;
  projectName: string;
  assigneeUsername?: string;
  createdAt: string;
  updatedAt: string;
}
