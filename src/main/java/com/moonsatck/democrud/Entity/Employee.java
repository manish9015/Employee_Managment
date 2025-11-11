package com.moonsatck.democrud.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CurrentTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.Where;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Inheritance
@SuperBuilder
@Table(name="msemployee")
@SQLDelete(sql="UPDATE msemployee SET is_deleted=true WHERE id=?")
@Where(clause = "is_deleted=false")
public class Employee extends AbstractPersist{

    @Id
    @Column
    private String id;

    @Column
    private String name;

    @Column
    private String email;

    @Column
    private String password;



}
