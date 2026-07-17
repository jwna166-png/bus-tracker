## Running the Project

Requires **Java 8+** (Swing is part of the JDK).

```bash
cd src
javac bustracker/*.java
java bustracker.MainFrame
```

This launches the demo GUI with sample buses, drivers, stops, and hubs pre-populated.

## Key Features

- Real-time arrival notifications via the Observer pattern
- Recursive dwell-time aggregation for nested transport hubs via the Composite pattern
- Cross-table selection: selecting a bus in the ETA or Bus table filters the stop list and highlights related rows
- Business rule enforcement — drivers are capped at 3 buses, validated at construction time

## License

This is a personal/academic project, shared for portfolio purposes.
