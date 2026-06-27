package be.cinescope.cinescope_backend.Model.BL;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import be.cinescope.cinescope_backend.Model.IntermediateTable.UserListMovie;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_list")
public class UserList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_list")
    private Integer idList;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(name = "name_list", nullable = false, length = 100)
    private String nameList;

    @CreationTimestamp
    @Column(name = "created_at_list", nullable = false, updatable = false)
    private LocalDateTime createdAtList;

    @OneToMany(mappedBy = "list", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserListMovie> movies = new ArrayList<>();

    public UserList() {
    }

    public UserList(User user, String nameList) {
        this.user = user;
        this.nameList = nameList;
    }

    public Integer getIdList() {
        return idList;
    }

    public void setIdList(Integer idList) {
        this.idList = idList;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getNameList() {
        return nameList;
    }

    public void setNameList(String nameList) {
        this.nameList = nameList;
    }

    public LocalDateTime getCreatedAtList() {
        return createdAtList;
    }

    public void setCreatedAtList(LocalDateTime createdAtList) {
        this.createdAtList = createdAtList;
    }

    public List<UserListMovie> getMovies() {
        return movies;
    }

    public void setMovies(List<UserListMovie> movies) {
        this.movies = movies;
    }
}
