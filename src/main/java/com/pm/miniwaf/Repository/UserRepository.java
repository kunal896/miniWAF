package com.pm.miniwaf.Repository;

import com.pm.miniwaf.Domain.DemoUser;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<DemoUser,Long> {
}
