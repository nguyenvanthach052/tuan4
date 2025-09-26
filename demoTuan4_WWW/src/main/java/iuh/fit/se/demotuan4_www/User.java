package iuh.fit.se.demotuan4_www;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class User {
    String name;
    int age;
    String address;

}