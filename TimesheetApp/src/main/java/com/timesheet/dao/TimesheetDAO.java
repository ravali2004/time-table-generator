package com.timesheet.dao;

import com.timesheet.entity.*;
import com.timesheet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class TimesheetDAO {

    public List<Timesheet> getTimesheetsByEmployeeId(int empId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Timesheet t JOIN FETCH t.project WHERE t.employee.id = :empId",
                Timesheet.class
            ).setParameter("empId", empId).list();
        }
    }

    public void addTimesheet(Timesheet timesheet) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(timesheet);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void updateHours(int timesheetId, int hours) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Timesheet t = session.get(Timesheet.class, timesheetId);
            if (t != null) {
                t.setHoursWorked(hours);
                session.update(t);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void deleteProject(int projectId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Project p = session.get(Project.class, projectId);
            if (p != null) {
                session.delete(p);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}