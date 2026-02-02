# Cafe API

Create a REST Api for a cafe that aims to display its menu to the patrons.

## Tasks

1. Map the model layer into Entity class
2. Create Repository, Service and Controller layers
3. Implement Exception handling
4. Validate the input using DTOs

## Model Layer

| Name                | Type         | Description                | Constraints |
|---------------------|--------------|----------------------------|-------------|
| id                  | Long         | Id                         | Primary Key |
| name                | String       | Title of the menu item     | Not Null    |
| description         | String       | Ingrediants and small desc | Null        |
| price               | Double       | Price of the item          | Not Null    |
| available_serv_size | List<String> | Available serving sizes    | Not Null    |
| drink_type          | Enum<String> | Type of Hot/Cold/Snack     | Not Null    |
| calories            | int          | Total calories             | Null        |

## Endpoints

| Endpoint       | Method | Description                  | Constraints                                 |
|----------------|--------|------------------------------|---------------------------------------------|
| /api/menu      | POST   | Create a new menu item       | Item details must be valid                  |
| /api/menu      | GET    | List all availble menu items |                                             |
| /api/menu/{id} | GET    | Fetch menu item based on ID  | Throw `ItemNotFoundException` if not found  |
| /api/menu/{id} | DELETE | Delete menu item based on ID | Throw `ItemNotFoundException` if not found  |