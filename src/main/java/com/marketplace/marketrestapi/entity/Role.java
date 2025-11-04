package com.marketplace.marketrestapi.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "role")
public class Role {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "role_id")
  private Long id;

  @Column(name = "role_name", nullable = false, unique = true)
  @Enumerated(value = EnumType.STRING)
  private RoleType name;

  @ManyToMany(mappedBy = "roles")
  private Set<User> users = new HashSet<>();

  public enum RoleType {
    ROLE_USER,
    ROLE_ADMIN
  }
}
