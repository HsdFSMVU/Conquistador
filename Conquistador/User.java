/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Çağlar
 */
public class User {
    private int userId;
    private String username;
    private String password;

    // Constructor (Yapıcı Metot)
    public User(int userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    // Getter ve Setter metotları buraya gelecek...
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    
}
