package com.example.techerp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder> {
    private ArrayList<AllProjects> projectList;

    public ProjectAdapter(ArrayList<AllProjects> projectList) {
        this.projectList = projectList;
    }

    public class ProjectViewHolder extends RecyclerView.ViewHolder {

        public TextView projectNumber, projectName, status;

        public ProjectViewHolder(@NonNull View itemView) {
            super(itemView);

            projectNumber = itemView.findViewById(R.id.tvProjectNumber);
            projectName = itemView.findViewById(R.id.tvProjectName);
            status = itemView.findViewById(R.id.tvProjectStatus);
        }
    }

    @NonNull
    @Override
    public ProjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.project_items, parent, false);
        return new ProjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProjectViewHolder holder, int position) {
        AllProjects project = projectList.get(position);

        holder.projectNumber.setText(String.valueOf(position + 1));
        holder.projectName.setText("Project: " + project.getProjectName());
        holder.status.setText("Status: " + project.getStatus());
    }

    @Override
    public int getItemCount() {
        return projectList.size();
    }
}
