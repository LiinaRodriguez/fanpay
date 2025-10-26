# Fan pay

# 📌 Use Cases & API Endpoints

## ✅ Use Cases

### User
- Register a new user (with referral system).  
- Authenticate user (login).  
- Enable / verify 2FA.  
- Retrieve user details.  

### Wallet
- Create wallet (automatically on user registration).  
- Get wallet balance.  
- Purchase tokens.  
- Gift tokens.  

### Transactions
- Transfer tokens between users.  
- Get all transactions by user.  
- Register welcome bonus transaction.  

---

## 🌐 API Endpoints

### 👤 User
| Method | Endpoint                   | Description                      |
|--------|----------------------------|----------------------------------|
| POST   | `/api/users/register`      | Register a new user              |
| POST   | `/api/users/login`         | Authenticate user                |
| POST   | `/api/users/enable-2fa`    | Enable 2FA                       |
| POST   | `/api/users/verify-2fa`    | Verify 2FA code                  |
| POST   | `/api/users/otp-code`      | Verify Otp code for login WIP    |
| GET    | `/api/users/{id}`          | Get user details                 |

### 💰 Wallet
| Method | Endpoint                          | Description         |
|--------|-----------------------------------|---------------------|
| GET    | `/api/wallets/{userId}`           | Get wallet balance  |
| POST   | `/api/wallets/{userId}/purchase`  | Deposit tokens      |
| POST   | `/api/wallets/{userId}/gift`      | Withdraw tokens     |

### 🔄 Transactions
| Method | Endpoint                           | Description                          |
|--------|------------------------------------|--------------------------------------|
| POST   | `/api/transactions/transfer`       | Transfer tokens between users        |
| GET    | `/api/transactions/{userId}`       | Get all transactions of a user       |
| POST   | `/api/transactions/welcome`        | Register welcome bonus transaction   |
