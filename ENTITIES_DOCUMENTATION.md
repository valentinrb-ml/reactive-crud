# Entities and Models Documentation

## Overview
This document describes the domain models and MongoDB entities created for the reactive CRUD application with user management, roles, permissions, and menu access control.

## Architecture Pattern: Clean Architecture

The project follows Clean Architecture principles with clear separation between:
- **Domain Layer**: Business logic and domain models (no framework dependencies)
- **Infrastructure Layer**: MongoDB entities with Spring Data annotations

---

## Domain Models (`domain/model/`)

These are pure Java objects representing business concepts, independent of any framework or database.

### 1. User
Represents a user in the system.

**Attributes:**
- `id`: Unique identifier
- `username`: Unique username for login
- `email`: Unique email address
- `password`: Hashed password
- `active`: User account status
- `roleIds`: Set of role identifiers assigned to the user
- `profileId`: Reference to user's profile
- `createdAt`, `updatedAt`: Timestamps
- `createdBy`, `updatedBy`: Audit fields

**Relationships:**
- Has many Roles (via roleIds)
- Has one Profile (via profileId)

---

### 2. Role
Represents a role that groups permissions (e.g., ADMIN, USER, MODERATOR).

**Attributes:**
- `id`: Unique identifier
- `name`: Unique role name (e.g., "ADMIN", "USER")
- `description`: Role description
- `permissionIds`: Set of permission identifiers
- `active`: Role status
- `createdAt`, `updatedAt`: Timestamps

**Relationships:**
- Has many Permissions (via permissionIds)
- Belongs to many Users

**Example Roles:**
- ADMIN: Full system access
- MODERATOR: Content management access
- USER: Basic user access

---

### 3. Permission
Represents a specific permission/action that can be performed.

**Attributes:**
- `id`: Unique identifier
- `name`: Human-readable permission name
- `code`: Unique permission code (e.g., "USER_CREATE", "POST_DELETE")
- `description`: Permission description
- `resource`: Resource being accessed (e.g., "users", "posts")
- `action`: Action being performed (e.g., "CREATE", "READ", "UPDATE", "DELETE")
- `active`: Permission status
- `createdAt`, `updatedAt`: Timestamps

**Relationships:**
- Belongs to many Roles
- Belongs to many Menus

**Example Permissions:**
```
- USER_CREATE: Create users
- USER_READ: View users
- USER_UPDATE: Update users
- USER_DELETE: Delete users
- POST_CREATE: Create posts
- POST_MODERATE: Moderate posts
```

---

### 4. Profile
Represents extended user information.

**Attributes:**
- `id`: Unique identifier
- `userId`: Reference to user
- `firstName`: User's first name
- `lastName`: User's last name
- `phoneNumber`: Contact number
- `address`: Physical address
- `city`: City
- `country`: Country
- `birthDate`: Date of birth
- `avatarUrl`: Profile picture URL
- `createdAt`, `updatedAt`: Timestamps

**Relationships:**
- Belongs to one User (via userId)

**Helper Methods:**
- `getFullName()`: Returns first + last name

---

### 5. Menu
Represents menu items that users can access based on their permissions.

**Attributes:**
- `id`: Unique identifier
- `name`: Menu display name
- `path`: Route/URL path
- `icon`: Icon identifier
- `order`: Display order
- `parentId`: Parent menu for hierarchical structure
- `permissionIds`: Required permissions to view this menu
- `visible`: Menu visibility status
- `active`: Menu active status
- `createdAt`, `updatedAt`: Timestamps

**Relationships:**
- Has many Permissions (via permissionIds)
- Has one Parent Menu (via parentId) - for sub-menus
- Has many Child Menus

**Example Menu Structure:**
```
Dashboard (parent)
Users (parent)
  ├─ User List (child)
  ├─ Create User (child)
  └─ User Roles (child)
Reports (parent)
Settings (parent)
```

---

## MongoDB Entities (`infrastructure/.../mongodb/entity/`)

These entities mirror the domain models but include MongoDB-specific annotations.

### Key Annotations Used:

- `@Document(collection = "...")`: Marks class as MongoDB document
- `@Id`: Primary key field
- `@Indexed`: Creates index for faster queries
- `@Indexed(unique = true)`: Creates unique index

### Collections:

1. **users**: User accounts
   - Indexes: username (unique), email (unique)

2. **roles**: User roles
   - Indexes: name (unique)

3. **permissions**: System permissions
   - Indexes: code (unique)

4. **profiles**: User profiles
   - Indexes: userId (unique)

5. **menus**: Application menus
   - Indexes: name, path

---

## Data Flow

```
MongoDB Entity → Mapper → Domain Model → Business Logic
                    ↓
              Application Service
                    ↓
               REST Controller
```

---

## Relationships Strategy for MongoDB

Since MongoDB is a NoSQL database, we use **document references** (storing IDs) rather than joins:

- **User ↔ Role**: User stores `roleIds[]`
- **Role ↔ Permission**: Role stores `permissionIds[]`
- **Menu ↔ Permission**: Menu stores `permissionIds[]`
- **User ↔ Profile**: User stores `profileId`, Profile stores `userId`

This approach is efficient for reactive programming with WebFlux.

---

## Security Considerations

1. **Password**: Should be hashed using BCrypt before storing
2. **Active Fields**: Allow soft-disable of users/roles/permissions
3. **Audit Fields**: Track who created/updated records and when
4. **Unique Constraints**: Prevent duplicate usernames/emails

---

## Example Usage Scenarios

### Scenario 1: User Registration
1. Create Profile entity
2. Create User entity with profileId
3. Assign default "USER" role
4. Return user menus based on role permissions

### Scenario 2: Check Menu Access
1. Get user's roles
2. Get permissions from those roles
3. Get menus that require those permissions
4. Return filtered menu list

### Scenario 3: Role-Based Action
1. User attempts action (e.g., delete post)
2. Check user's roles
3. Check if roles have required permission (e.g., POST_DELETE)
4. Allow or deny action

---

## Next Steps (Implementation Order)

1. ✅ Domain Models
2. ✅ MongoDB Entities
3. ⏳ Mappers (Entity ↔ Model conversion)
4. ⏳ Repository Interfaces (Port Out)
5. ⏳ Use Case Interfaces (Port In)
6. ⏳ Service Implementation (Application Layer)
7. ⏳ REST Controllers & DTOs
8. ⏳ Security Configuration (JWT, Authentication)
9. ⏳ Exception Handlers
10. ⏳ Unit & Integration Tests

---

## Educational Notes

This structure demonstrates:
- **Clean Architecture**: Clear layer separation
- **Dependency Inversion**: Domain doesn't depend on infrastructure
- **Single Responsibility**: Each class has one clear purpose
- **RBAC Pattern**: Role-Based Access Control implementation
- **Reactive Programming**: Ready for WebFlux reactive streams
- **NoSQL Design**: Document-oriented data modeling

---

**Created for educational purposes** - Spring WebFlux Reactive CRUD with MongoDB
