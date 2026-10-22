package E_commerWeb.E_Commer.basseEnity;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseSoftDeleteEntity  {
    private LocalDateTime deletedAt;
}
