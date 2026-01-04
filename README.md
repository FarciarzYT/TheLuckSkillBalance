## Inspiration

This project was inspired by the following video:

https://www.youtube.com/watch?v=3LopI4YeC4I&t=218s

The goal is to reconstruct the idea presented in the video by
translating it into a simple programmatic model and observing
its behavior through a CLI-based simulation.

The project explores the relationship between:
- skill (`skill`)
- randomness / luck (`luck`)

and how these factors influence the final ranking of participants.

---

## Observations

From this simulation, it is clear that both skill and luck influence the final
ranking of contestants. Participants with higher luck can sometimes outperform
others with slightly better skills, highlighting the role of randomness in
competitive outcomes.

Even when contestants have the same skill level, luck can affect their ranking.
However, the highest-ranking participants typically have a combination of both
high skill and favorable luck. As the number of contestants increases, skill
levels tend to converge, making luck an important differentiating factor,
but not the only one.

---

## TL;DR;
- Both skill and luck influence ranking outcomes.
- Luck can provide an advantage, especially among contestants with similar skills.
- The top-ranking participants usually combine high skill with favorable luck.
- With more contestants, skill differences flatten, making luck more noticeable,
  but skill remains important.
---

## Requirements
- Java 17+ 
- Console / Terminal

---

## Usage 

```bash
  java Main --count 100
```

flag ```--count (int)``` is used for number of contestants