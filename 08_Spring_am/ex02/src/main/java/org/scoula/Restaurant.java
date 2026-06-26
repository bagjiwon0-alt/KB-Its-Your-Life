package org.scoula;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Data   // @Getter, @Setter @RequiredArgsConstructor, @ToString, @EqualsAndHashCode 자동생성
public class Restaurant {
    @Autowired
    private Chef chef;
}
