package vn.iotstar.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "Video")
@NamedQuery(name = "Video.findAll", query = "SELECT v FROM Video v")
@NamedQuery(name = "Video.findByTitle", query = "SELECT v FROM Video v WHERE v.title LIKE :title")
public class Video implements Serializable{/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	  	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;
	    
	    @Column(name = "title")
	    private String title;
	    
	    @Column(name = "description", columnDefinition = "TEXT")
	    private String description;
	    
	    @Column(name = "url")
	    private String url;
	    
	    @Column(name = "thumbnail")
	    private String thumbnail;
	    
	    @Column(name = "views")
	    private int views;
	    
	    @Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "created_at")
	    private Date createdAt;
	    
	    @Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "updated_at")
	    private Date updatedAt;
	    
	    @ManyToOne
	    @JoinColumn(name = "category_id")
	    private Category category;
	    
	    @ManyToOne
	    @JoinColumn(name = "user_id")
	    private Users user;

}
