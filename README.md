Coroutines Learning Path - Implementation Sequence
Here are the use cases again, in order from beginner to advanced:
1. Sequential Network Calls (Beginner)
Scenario: Fetch user profile, then fetch user's posts, then fetch comments on posts.
Key Learning: Basic suspend functions, sequential async operations, how suspension works, error handling with try-catch, understanding that sequential suspend calls wait for each other.
Implementation Focus: Make three suspend functions, call them one after another, see how execution pauses and resumes. Observe thread behavior - likely same thread throughout but execution is sequential.

2. Parallel Network Calls (Beginner-Intermediate)
Scenario: Fetch user profile, posts, and followers simultaneously. Wait for all three, then combine results.
Key Learning: async/await pattern, parallel execution, Deferred type, exception handling when one parallel task fails, understanding that async starts immediately but await waits for result.
Implementation Focus: Launch three async operations, see they run in parallel, await all results. Experiment with cancelling one - see others get cancelled too.

3. Timeout Handling (Intermediate)
Scenario: Make a network call but cancel it if it takes longer than 5 seconds. Show error to user if timeout.
Key Learning: withTimeout and withTimeoutOrNull, TimeoutCancellationException, graceful timeout handling, resource cleanup on timeout.
Implementation Focus: Use withTimeout, deliberately make a slow operation, see it get cancelled. Handle the exception, show appropriate UI.

4. Cancellation with Cleanup (Intermediate)
Scenario: Download a large file. User can cancel download. Must close file, delete partial download, update UI when cancelled.
Key Learning: Cooperative cancellation, try-finally for cleanup, isActive checks, resource management during cancellation, NonCancellable for critical cleanup.
Implementation Focus: Implement download loop with yield() or isActive checks. Add finally block for cleanup. Cancel download mid-way, verify cleanup runs.

5. Retry Logic (Intermediate)
Scenario: Make API call. If it fails, retry up to 3 times with exponential backoff. Give up after 3 failures.
Key Learning: Exception handling in coroutines, retry patterns, delay() for backoff, maintaining state across retries.
Implementation Focus: Wrap network call in retry loop. Catch exceptions, delay, retry. Count attempts. Show how suspension allows waiting without blocking.

6. Polling with Cancellation (Intermediate)
Scenario: Poll a server every 30 seconds for updates. Start when screen opens, stop when screen closes.
Key Learning: Infinite loops in coroutines, delay() for intervals, lifecycle-aware cancellation, scope management.
Implementation Focus: Create infinite loop with delay. Launch in lifecycleScope. Navigate away from screen, verify polling stops automatically.

7. Search Debouncing (Intermediate-Advanced)
Scenario: Search bar where typing triggers API calls. Only search after user stops typing for 300ms. Cancel previous search if new one starts.
Key Learning: Cancellation of previous work, delay for debouncing, Job management, rapid cancellation and restart pattern.
Implementation Focus: Each keystroke cancels previous search Job and starts new one with delay. See how rapid typing doesn't trigger multiple searches.

8. Progress Tracking (Intermediate-Advanced)
Scenario: Upload multiple files. Show progress for each file and overall progress. Update UI as each completes.
Key Learning: Multiple concurrent operations with individual tracking, communication between coroutines and UI, Flow or Channel for progress updates, combining multiple progress streams.
Implementation Focus: Launch async for each file, emit progress updates, collect on UI. See how multiple streams combine for overall progress.

9. Producer-Consumer with Channel (Advanced)
Scenario: One coroutine produces data (reads log file), another consumes (processes and saves to database). Producer is faster than consumer.
Key Learning: Channel for communication, backpressure handling, buffering strategies, closing channels properly.
Implementation Focus: Create Channel, launch producer and consumer coroutines. See how backpressure works when consumer is slow. Experiment with different channel capacities.

10. State Management with StateFlow (Advanced)
Scenario: ViewModel exposes UI state (loading, success, error). Multiple parts of UI observe state. State updates trigger UI changes.
Key Learning: StateFlow for state, hot vs cold streams, multiple collectors on same flow, state updates from coroutines.
Implementation Focus: Create StateFlow in ViewModel. Launch coroutine that updates state based on operations. Collect in UI, see updates. Multiple collectors see same state.

11. Combining Multiple Data Sources (Advanced)
Scenario: Dashboard needs data from 3 APIs. Combine results. If any fails, show partial data with error indicator. Refresh all periodically.
Key Learning: Multiple parallel operations, partial failure handling, data combination, periodic refresh loops.
Implementation Focus: Use async for three calls. Use try-catch individually to capture failures. Combine results even if some failed. Add infinite loop with delay for refresh.

12. Cooperative Cancellation in Computation (Advanced)
Scenario: Calculate prime numbers up to a large number. User can cancel. Computation should stop reasonably quickly when cancelled.
Key Learning: Making CPU-bound work cancellable, yield() or isActive in loops, performance of cancellation checks, balancing responsiveness vs overhead.
Implementation Focus: Write computation loop without cancellation - see it ignores cancel. Add yield() every N iterations, see cancellation works. Experiment with check frequency.

13. Structured Concurrency Example (Advanced)
Scenario: Load screen with multiple sections. Each section loads independently. If user navigates away, all loading stops. If one section fails critically, cancel all and show error.
Key Learning: Parent-child relationship, scope hierarchy, automatic cancellation cascade, SupervisorScope for independent failures.
Implementation Focus: Launch parent coroutine with children for each section. Cancel parent, see all children stop. Compare with SupervisorScope where one failure doesn't stop others.

14. Flow Transformations (Advanced)
Scenario: User enters text, search backend as they type, display results. Transform: debounce, filter out short queries, map to search requests, catch errors, display.
Key Learning: Flow operators, flow transformations, error handling in flows, flowOn for context switching.
Implementation Focus: Create Flow from text input. Apply debounce, filter, map operators. Use flowOn to switch to IO dispatcher for network. Collect on main thread for UI.

15. Supervisor Pattern (Advanced)
Scenario: Background service runs multiple independent tasks (sync contacts, sync messages, sync photos). If one fails, others continue.
Key Learning: SupervisorJob vs regular Job, independent failure handling, error handling per child, CoroutineExceptionHandler.
Implementation Focus: Launch multiple coroutines under SupervisorScope. Make one throw exception, see others continue. Compare with regular scope where all would be cancelled.

16. Testing Coroutines (Advanced)
Scenario: Test a repository that makes network calls. Verify correct behavior, error handling, timeout handling.
Key Learning: runTest for deterministic testing, TestDispatchers, advancing virtual time, verifying suspension and resumption.
Implementation Focus: Write tests using runTest. Verify async operations complete. Test timeout scenarios by advancing time. Mock network layer, verify coroutine behavior.
