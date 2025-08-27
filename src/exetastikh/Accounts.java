/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exetastikh;

/**
 *
 * @author CHKALLERGIS
 */
public class Accounts {
    public static  String USERNAME = "root";
    public static  String PASSWORD = "1234";
    public static  String CONN_STRING = 
            "jdbc:mysql://localhost:3307/exetastikh";
    public static Menu m = new Menu();
    public static Login l = new Login();
    public static Employee_Search es = new Employee_Search();
    public static Employee_Insert ei = new Employee_Insert();
    public static Employee_Update eu = new Employee_Update();
    public static Employee_Delete ed = new Employee_Delete();
    public static Employee_Position_Search eps = new Employee_Position_Search();
    public static Employee_Position_Insert epi = new Employee_Position_Insert();
    public static Employee_Position_Update epu = new Employee_Position_Update();
    public static Attendance_Search as = new Attendance_Search();
    public static Attendance_Update au = new Attendance_Update();
    public static Attendance_Insert ai = new Attendance_Insert();
    public static Authorized_Search ats = new Authorized_Search();
    public static Authorized_Insert ati = new Authorized_Insert();
    public static Authorized_Update atu = new Authorized_Update();
    public static Worker_Types_Search wts = new Worker_Types_Search();
    public static Phones_Search ps = new Phones_Search();
    public static Phones_Insert pi = new Phones_Insert();
    public static Phones_Update pu = new Phones_Update();
    public static Emails_Search ems = new Emails_Search();
    public static Emails_Insert emi = new Emails_Insert();
    public static Emails_Update emu = new Emails_Update();
    public static Misthodosia_Insert mi = new Misthodosia_Insert();
    public static Misthodosia_Search ms = new Misthodosia_Search();
    public static Misthodosia_Update mu = new Misthodosia_Update();
    public static FirstLastName f = new FirstLastName();
    public static Phones p = new Phones();
    public static Attendance a = new Attendance();
    public static Employee_List el = new Employee_List();
    public static Employee_Misthodosia em = new Employee_Misthodosia();
}
