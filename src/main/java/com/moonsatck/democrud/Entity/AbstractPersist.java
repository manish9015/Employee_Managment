package com.moonsatck.democrud.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CurrentTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@MappedSuperclass
@Getter
@Setter
public class AbstractPersist implements Serializable {

    @CurrentTimestamp
    private LocalDateTime createdOn;

    @UpdateTimestamp
    private LocalDateTime updatedOn;

    @Column(name="IS_ACTIVE")
    private boolean isactive=Boolean.TRUE;

    @Column(name="IS_DELETED")
    private boolean deleted=Boolean.FALSE;

}
