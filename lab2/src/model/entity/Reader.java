package model.entity;

import javax.xml.crypto.Data;
import java.util.Date;
import java.util.Objects;

public class Reader {
    private Integer id;
    private String name;
    private String surname;
    private String email;
    private String phone;
    private Date birthdayDate;

    public Reader() {}

    public Reader(Integer id, String name, String surname, String email, String phone, Date birthdayDate) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.phone = phone;
        this.birthdayDate = birthdayDate;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Date getBirthdayDate() { return birthdayDate; }
    public void setBirthdayDate(Date birthdayDate) { this.birthdayDate = birthdayDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reader reader = (Reader) o;
        return Objects.equals(id, reader.id) && Objects.equals(email, reader.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }
}