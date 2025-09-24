package ums.dao;

public interface AdminDao {
    boolean verifyLogin(String username, String password);
}