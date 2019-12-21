package com.vp.org.pojo;

public class AdminInfo {
  
  private int id;
  private String admin;
  private String password;
  private String department;
  private String name;
  private String organization;
  private String address;
  private String phone;
  private String email;
  private String qq;


  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }


  public String getAdmin() {
    return admin;
  }

  public void setAdmin(String admin) {
    this.admin = admin;
  }


  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }


  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }


  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public String getOrganization() {
    return organization;
  }

  public void setOrganization(String organization) {
    this.organization = organization;
  }


  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }


  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }


  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }


  public String getQq() {
    return qq;
  }

  public void setQq(String qq) {
    this.qq = qq;
  }

  @Override
  public String toString() {
    return "AdminInfo{" +
            "id=" + id +
            ", admin='" + admin + '\'' +
            ", password='" + password + '\'' +
            ", department='" + department + '\'' +
            ", name='" + name + '\'' +
            ", organization='" + organization + '\'' +
            ", address='" + address + '\'' +
            ", phone='" + phone + '\'' +
            ", email='" + email + '\'' +
            ", qq='" + qq + '\'' +
            '}';
  }
}
