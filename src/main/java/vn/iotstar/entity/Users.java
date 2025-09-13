package vn.iotstar.entity;

import java.sql.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "users")
public class Users {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "avatar")
	private String avatar;
	public Users(int id, String avatar, Date createDate, String email, String fullname, String password, String phone,
			int roleid, String username) {
		this.id = id;
		this.avatar = avatar;
		this.createDate = createDate;
		this.email = email;
		this.fullname = fullname;
		this.password = password;
		this.phone = phone;
		this.roleid = roleid;
		this.username = username;
	}
	@Column(name = "createdDate")
	private Date createDate;
	@Column(name = "email")
	private String email;
	@Column(name = "fullname")
	private String fullname;
	@Column(name = "password")
	private String password;
	@Column(name = "phone")
	private String phone;
	@Column(name = "roleid")
	private int roleid;
	@Column(name = "username")
	private String username;
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private List<Category> categories;
}
