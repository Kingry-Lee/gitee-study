package com.vp.org.pojo;

public class BookInfo {

  private int id;
  private String productNum;
  private String name;
  private double price;
  private double discountPrice;
  private String img;
  private String details;
  private double discount;
  private String status;
  private String type;
  private String deadline;
  private String fitSpecialty;
  private String fitGrade;
  private String author;
  private String publishHouse;
  private String publishDate;
  private String isbn;
  private String grade;
  private int integral;
  private String merchantName;
  private String uploadTime;
  private String bigImg;
  private int exchange;


  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }


  public String getProductNum() {
    return productNum;
  }

  public void setProductNum(String productNum) {
    this.productNum = productNum;
  }


  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }


  public double getDiscountPrice() {
    return discountPrice;
  }

  public void setDiscountPrice(double discountPrice) {
    this.discountPrice = discountPrice;
  }


  public String getImg() {
    return img;
  }

  public void setImg(String img) {
    this.img = img;
  }


  public String getDetails() {
    return details;
  }

  public void setDetails(String details) {
    this.details = details;
  }


  public double getDiscount() {
    return discount;
  }

  public void setDiscount(double discount) {
    this.discount = discount;
  }


  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }


  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }


  public String getDeadline() {
    return deadline;
  }

  public void setDeadline(String deadline) {
    this.deadline = deadline;
  }


  public String getFitSpecialty() {
    return fitSpecialty;
  }

  public void setFitSpecialty(String fitSpecialty) {
    this.fitSpecialty = fitSpecialty;
  }


  public String getFitGrade() {
    return fitGrade;
  }

  public void setFitGrade(String fitGrade) {
    this.fitGrade = fitGrade;
  }


  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }


  public String getPublishHouse() {
    return publishHouse;
  }

  public void setPublishHouse(String publishHouse) {
    this.publishHouse = publishHouse;
  }


  public String getPublishDate() {
    return publishDate;
  }

  public void setPublishDate(String publishDate) {
    this.publishDate = publishDate;
  }


  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }


  public String getGrade() {
    return grade;
  }

  public void setGrade(String grade) {
    this.grade = grade;
  }


  public int getIntegral() {
    return integral;
  }

  public void setIntegral(int integral) {
    this.integral = integral;
  }


  public String getMerchantName() {
    return merchantName;
  }

  public void setMerchantName(String merchantName) {
    this.merchantName = merchantName;
  }


  public String getUploadTime() {
    return uploadTime;
  }

  public void setUploadTime(String uploadTime) {
    this.uploadTime = uploadTime;
  }


  public String getBigImg() {
    return bigImg;
  }

  public void setBigImg(String bigImg) {
    this.bigImg = bigImg;
  }


  public int getExchange() {
    return exchange;
  }

  public void setExchange(int exchange) {
    this.exchange = exchange;
  }


  @Override
  public String toString() {
    return "BookInfo{" +
            "id=" + id +
            ", productNum='" + productNum + '\'' +
            ", name='" + name + '\'' +
            ", price=" + price +
            ", discountPrice=" + discountPrice +
            ", img='" + img + '\'' +
            ", details='" + details + '\'' +
            ", discount=" + discount +
            ", status='" + status + '\'' +
            ", type='" + type + '\'' +
            ", deadline='" + deadline + '\'' +
            ", fitSpecialty='" + fitSpecialty + '\'' +
            ", fitGrade='" + fitGrade + '\'' +
            ", author='" + author + '\'' +
            ", publishHouse='" + publishHouse + '\'' +
            ", publishDate='" + publishDate + '\'' +
            ", isbn='" + isbn + '\'' +
            ", grade='" + grade + '\'' +
            ", integral=" + integral +
            ", merchantName='" + merchantName + '\'' +
            ", uploadTime='" + uploadTime + '\'' +
            ", bigImg='" + bigImg + '\'' +
            ", exchange=" + exchange +
            '}';
  }
}
