# Weather site (Servlets + JSP + H2)

Register / log in, look up the weather (your own JavaScript), every search is saved in a database,
and two pages show data from it.

## Run it

1. Copy your `background_videos` folder into `src/main/webapp/static/`.
2. Put your OpenWeatherMap key in `apiKey` in `static/weather.js`.
3. Run `.\run-tomcat.ps1`, or use the VS Code task **Build and run with Tomcat**.
   The first time, enter the admin username and password when prompted. The password is entered securely.
4. Open `http://localhost:8080/weatherapp/`.

The admin account can see all registered users and all saved weather searches at `/admin`.
New registrations always receive the regular `user` role. To configure or reset the admin account when
starting Tomcat manually, set `WEATHERAPP_ADMIN_USERNAME` and `WEATHERAPP_ADMIN_PASSWORD` in the
Tomcat process environment before startup.

The script uses Tomcat at `C:\apache-tomcat-9.0.118`. Use a custom location with:
`.\run-tomcat.ps1 -TomcatHome "C:\path\to\apache-tomcat-9.0.118"`

DB viewer: `http://localhost:8080/weatherapp/h2-console`
(URL `jdbc:h2:~/weatherapp-db/data;AUTO_SERVER=TRUE`, user `sa`, empty password).

## How a request flows

Browser -> Tomcat -> **AuthFilter** (logged in?) -> **Servlet** (Java + SQL) -> forward -> **JSP** -> HTML to the browser

## The files (read them in this order)

| # | File | What it does |
|---|---|---|
| 1 | `db/DatabaseManager` | Opens a connection to the database |
| 2 | `AppInitListener` | At startup, creates the tables `users` and `searches` |
| 3 | `auth/RegisterServlet` + `register.jsp` | Form 1: INSERT a new user |
| 4 | `auth/LoginServlet` + `login.jsp` | Form 2: SELECT the user, save the name in the session |
| 5 | `auth/AuthFilter` | Blocks the pages if there is no login |
| 6 | `auth/LogoutServlet` | Ends the session |
| 7 | `WeatherServlet` + `weather.jsp` + `weather.js` | The weather page |
| 8 | `SaveServlet` | `weather.js` calls it; INSERT the search |
| 9 | `HistoryServlet` + `history.jsp` | Info page 1: my searches (SELECT ... WHERE) |
| 10 | `PopularServlet` + `popular.jsp` | Info page 2: top cities (SELECT ... GROUP BY) |

## Every servlet has the same 3 steps

1. Read the input: `request.getParameter("...")` or the session.
2. Talk to the database: `PreparedStatement` with `?`.
3. Show the result: `forward` to a JSP (with `setAttribute`) or `sendRedirect`.

## Live-coding ideas

- Add a `humidity` column: tables (`AppInitListener`), `SaveServlet`, `saveSearch` in `weather.js`, `history.jsp`.
  (Delete the folder `~/weatherapp-db` first so the table is created again.)
- Change the Popular page to the hottest searches: in `PopularServlet` use `SELECT city, MAX(temp) ... ORDER BY MAX(temp) DESC`.
- Change `LIMIT 10` to `LIMIT 3`.
- Change a colour in `static/pages.css`.

## Known limits (good to mention yourself)

- Passwords are stored as plain text. This is a classroom demo, not production authentication.
- The app is designed for local classroom use; it does not include production-grade account recovery,
  rate limiting, or database access controls.
