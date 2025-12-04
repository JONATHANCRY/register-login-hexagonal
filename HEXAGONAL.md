Port
-
- Nó là interface
- Nó không dùng công nghệ
- Nó mô tả hành vi chứ không trả lời DB là gì
- Nó được adapter implement (Outbound) hoặc controller gọi (Inbound)
- 
Outbound Post
-
- chỉ là 1 interface, không dùng công nghệ @Repository, JpaRepository
- không có annotation spring
- Biểu diễn điều Domain cần từ bên ngoài, tách domain khỏi kỹ thuật
- Domain, use case chỉ gọi đến port , không cần biết bên ngoài dùng kỹ thuật gì
- Có Adapter implement nó
- vd:
public interface UserRepository {
User save(User user);
boolean existsByEmail(String email);
}

Inbound Port
-
- là 1 Interface, không dùng công nghệ
- Mô tả 1 use case : đăng ký người dùng
- Adapter gọi nó , controller gọi nó
- là cửa vào của hệ thông
- vd :public interface RegisterUserUseCase {
  User register(RegisterCommand command);
  }

Adapter
-
- Là lớp IMPLEMENTS Port và dùng công nghệ thật để kết nối domain với thế giới bên ngoài.
-  Implements Port	:Thực thi hành vi mà domain yêu cầu
-  Dùng công nghệ thật:	JPA, WebClient, Kafka, Redis…
-  Chuyển đổi dữ liệu:	Domain ↔ Entity/DTO
-  Nằm ở rìa ứng dụng:	Không chứa logic nghiệp vụ
-  Có thể thay thế:	Đổi DB/API không ảnh hưởng domain

Inbound Adapter
-
- Nó nhận request từ bên ngoài (HTTP / JSON).
- Nó chuyển dữ liệu (DTO → Command).
- Nó gọi Use Case (registerUserUseCase.register()).
- Không chứa logic nghiệp vụ, chỉ là cổng giao tiếp.
- Nếu đổi REST thành Kafka/GQL/gRPC, chỉ cần đổi adapter này.
- → Nhiệm vụ: đưa dữ liệu từ outside → vào domain.
- vd 
- :@RestController
  @RequestMapping("/users")
  public class UserController {

  private final RegisterUserUseCase registerUserUseCase;

  public UserController(RegisterUserUseCase registerUserUseCase) {
  this.registerUserUseCase = registerUserUseCase;
  }

  @PostMapping("/register")
  public UserResponse register(@RequestBody RegisterRequest req) {
  return UserMapper.toResponse(
  registerUserUseCase.register(
  new RegisterCommand(req.email(), req.password())
  )
  );
  }
  }

Outbound
-
- Hệ thống GỌI RA bên ngoài
- Lớp nằm ở rìa ứng dụng, có nhiệm vụ kết nối Domain với thế giới bên ngoài thông qua việc IMPLEMENT Port hoặc gọi Port.
- Implemant port
- dùng công nghệ
- Domain gọi bên ngoài thông qua adapter
- thay đổi Outbound không ảnh hưởng domain
- -> giúp domain gọi ra bên ngoài (db,,,)
- vd: @Component
  public class UserPersistenceAdapter implements UserRepository {

  private final JpaUserRepository jpa;

  public UserPersistenceAdapter(JpaUserRepository jpa) {
  this.jpa = jpa;
  }

  @Override
  public User save(User user) {
  UserEntity entity = UserMapper.toEntity(user);
  UserEntity saved = jpa.save(entity);
  return UserMapper.toDomain(saved);
  }

  @Override
  public boolean existsByEmail(String email) {
  return jpa.existsByEmail(email);
  }
  }

Model
-
- Model = thuần java + nghiệp vụ
- Không framework, không DB, không HTTP.
- không chứa annotation @Entity, ...
- không chứa logic gọi controller ,db
- không chứa DTO,request, response
- không chưa logic use case
- liên kết với entity qua mapper

Persistence
-
- Tất cả những gì liên quan đến lưu trũ dữ liệu: jpa Entity, jpa repositoty, mapper
- Luôn là Outbound Adapter 
- Nhận domain model (User)
- Chuyển sang Entity (UserEntity)
- Gọi JPA/Báo DB để lưu
- Lấy dữ liệu từ DB
- Chuyển Entity → Domain model
- Trả về domain cho Use Case
