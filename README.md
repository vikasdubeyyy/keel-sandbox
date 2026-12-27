# keel-sandbox

The practice repository for [Keel](https://github.com/vikasdubeyyy/keel), a small LLM agent that
migrates Java code one class at a time. It is a tiny Maven project, made up for the exercise, that
still uses `OldClient`. The job is to move it to `Client`, as described in [`PLAN.md`](PLAN.md).

The starting point is the `baseline` tag. From the Keel folder:

```
git clone https://github.com/vikasdubeyyy/keel-sandbox sandbox
git -C sandbox switch -c practice baseline
```

At `baseline` the project has 11 passing tests (`mvn test`).
On this branch it needs JDK 25; the `baseline` tag still builds with Java 17.

MIT licensed, see [`LICENSE`](LICENSE).
