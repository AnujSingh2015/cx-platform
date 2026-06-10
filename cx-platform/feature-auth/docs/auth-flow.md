Client
|
|  POST /api/auth/login
v
AuthController
|
|  authService.authenticate(username, password)
v
AuthService
|
|  AuthenticationManager.authenticate()
v
DaoAuthenticationProvider
|
|  loadUserByUsername()
v
CustomUserDetailsService
|
|  UserRepository (DB)
v
Database (User)
|
|  password match success
v
AuthService
|
|  generateToken()
|  generateRefreshToken()
v
JwtService
|
|  JJWT builds token
v
AuthService
|
|  JwtResponse (access + refresh)
v
Client receives tokens