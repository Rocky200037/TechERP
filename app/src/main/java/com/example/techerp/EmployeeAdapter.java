package com.example.techerp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder> {
    private ArrayList<UserProfile> employeesList;

    public EmployeeAdapter(ArrayList<UserProfile> employeesList) {
        this.employeesList = employeesList;
    }

    public class EmployeeViewHolder extends RecyclerView.ViewHolder {

        public TextView employeeNumber, employeeName, empID, department;

        public EmployeeViewHolder(@NonNull View itemView) {
            super(itemView);

            employeeNumber = itemView.findViewById(R.id.tvEmployeeNumber);
            employeeName = itemView.findViewById(R.id.tvEmployeeName);
            empID = itemView.findViewById(R.id.tvEmpID);
            department = itemView.findViewById(R.id.tvDepartment);
        }
    }

    @NonNull
    @Override
    public EmployeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.employee_list, parent, false);
        return new EmployeeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmployeeViewHolder holder, int position) {
        UserProfile employee = employeesList.get(position);

        holder.employeeNumber.setText(String.valueOf(position + 1));
        holder.employeeName.setText("Employee Name: " + employee.getEmployeeName());
        holder.empID.setText("Employee ID: " + employee.getEmployeeID());
        holder.department.setText("Department: " + employee.getDepartment());
    }

    @Override
    public int getItemCount() {
        return employeesList.size();
    }
}
