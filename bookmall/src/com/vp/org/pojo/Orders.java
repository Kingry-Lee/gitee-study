package com.vp.org.pojo;

public class Orders {

  private int id;
  private String orderNum;
  private int userId;
  private String orderName;
  private String deliverType;
  private String createTime;
  private String status;
  private double price;
  private String payNum;
  private String goodsCharge;
  private int count;
  private String phone;
  private String orderStatus;
  private String userName;
  private String goodsName;
  private String author;
  private String isbn;


  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }


  public String getOrderNum() {
    return orderNum;
  }

  public void setOrderNum(String orderNum) {
    this.orderNum = orderNum;
  }


  public int getUserId() {
    return userId;
  }

  public void setUserId(int userId) {
    this.userId = userId;
  }


  public String getOrderName() {
    return orderName;
  }

  public void setOrderName(String orderName) {
    this.orderName = orderName;
  }


  public String getDeliverType() {
    return deliverType;
  }

  public void setDeliverType(String deliverType) {
    this.deliverType = deliverType;
  }


  public String getCreateTime() {
    return createTime;
  }

  public void setCreateTime(String createTime) {
    this.createTime = createTime;
  }


  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }


  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }


  public String getPayNum() {
    return payNum;
  }

  public void setPayNum(String payNum) {
    this.payNum = payNum;
  }


  public String getGoodsCharge() {
    return goodsCharge;
  }

  public void setGoodsCharge(String goodsCharge) {
    this.goodsCharge = goodsCharge;
  }


  public int getCount() {
    return count;
  }

  public void setCount(int count) {
    this.count = count;
  }


  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }


  public String getOrderStatus() {
    return orderStatus;
  }

  public void setOrderStatus(String orderStatus) {
    this.orderStatus = orderStatus;
  }


  public String getUserName() {
    return userName;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }


  public String getGoodsName() {
    return goodsName;
  }

  public void setGoodsName(String goodsName) {
    this.goodsName = goodsName;
  }


  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }


  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }


  @Override
  public String toString() {
    return "Orders{" +
            "id=" + id +
            ", orderNum='" + orderNum + '\'' +
            ", userId=" + userId +
            ", orderName='" + orderName + '\'' +
            ", deliverType='" + deliverType + '\'' +
            ", createTime='" + createTime + '\'' +
            ", status='" + status + '\'' +
            ", price=" + price +
            ", payNum='" + payNum + '\'' +
            ", goodsCharge='" + goodsCharge + '\'' +
            ", count=" + count +
            ", phone='" + phone + '\'' +
            ", orderStatus='" + orderStatus + '\'' +
            ", userName='" + userName + '\'' +
            ", goodsName='" + goodsName + '\'' +
            ", author='" + author + '\'' +
            ", isbn='" + isbn + '\'' +
            '}';
  }
}
