package com.timesheet;

import com.timesheet.dao.TimesheetDAO;
import com.timesheet.entity.*;
import com.timesheet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;
import java.util.List;

public class App {
    public static void main(String[] args) {
        TimesheetDAO dao = new TimesheetDAO();

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Employee emp = new Employee("John Doe", "Developer", "IT");
            Project proj = new Project("HR Portal", "ABC Corp");
            session.save(emp);
            session.save(proj);

            tx.commit();

            Timesheet t = new Timesheet(emp, proj, new Date(), 8);
            dao.addTimesheet(t);

            List<Timesheet> timesheets = dao.getTimesheetsByEmployeeId(emp.getId());
            for (Timesheet ts : timesheets) {
                System.out.println("Project: " + ts.getProject().getProjectName() +
                                   ", Hours: " + ts.getHoursWorked());
            }

            dao.updateHours(t.getId(), 10);
        }
    }
}