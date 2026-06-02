You are a senior frontend engineer and UI/UX designer.

Build a complete, production-ready frontend for a "Restaurant Management System (RMS)" using the provided JSON schema.

GENERAL REQUIREMENTS:
- Clean, modern UI (minimalist, professional)
- Responsive design (desktop-first)
- Use consistent spacing, typography, and system
- Sidebar navigation + top bar
- Role-based UI rendering
Tech stack:
- html, css, javascript
- for backend: java, PostgreSQL



THEME:
- Primary: #2E7D32 (green)
- Secondary: #FFC107 (amber)
- Use soft shadows, rounded corners, and clean cards

ROLES:
Admin, Waiter, Chef, Cashier

CORE PAGES TO IMPLEMENT:
1. LoginPage
2. DashboardPage (role-based)
3. MenuPage (CRUD interface)
4. CreateOrderPage (cart system)
5. OrdersPage (table + filters + status updates)
6. KitchenPage (live order tracking)
7. PaymentPage (bill + payment flow)
8. UserManagementPage (Admin only)

FUNCTIONAL REQUIREMENTS:
- Authentication UI (no backend logic, just structure)
- Dynamic tables for orders and menu
- Status badges with colors:
  - pending = orange
  - preparing = blue
  - served = green
  - paid = gray
- Forms must include validation states
- Use reusable components:
  - Buttons
  - Cards
  - Tables
  - Modals
  - Input fields

DATA HANDLING:
- Use the provided JSON schema as the single source of truth
- Simulate data with mock JSON
- Structure code to easily plug into real APIs later

UX REQUIREMENTS:
- Fast navigation between pages
- Clear call-to-action buttons
- Visual feedback on actions (loading, success, error states)
- Clean layout (avoid clutter)

COMPONENT STRUCTURE:
- /components (reusable UI)
- /pages (each screen)
- /layouts (sidebar + header)
- /data (mock data from schema)
- /types (interfaces/models)

EXTRA:
- Include empty states (no orders, no menu items)
- Include loading skeletons
- Use icons where necessary

OUTPUT:
- Full frontend code
- Well-structured files
- Readable and maintainable

IMPORTANT:
Do NOT overcomplicate.
Focus on clarity, usability, and scalability.