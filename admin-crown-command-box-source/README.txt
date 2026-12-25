ADMIN CROWN COMMAND BOX (source code - you must build it)

What it does: while WEARING the Admin Crown, type  /crown give @s diamond 64
or  /crown <any command, including other mods' commands>  and it runs with full permissions,
even in a world with cheats off.

I could not compile or test this. Expect to fix a few Minecraft class/method names.

HOW TO BUILD
1. Install JDK 25 (Adoptium) and IntelliJ IDEA Community.
2. Go to https://fabricmc.net/develop/template/ , pick Minecraft 26.3, any mod id/package "admincrown", and download.
3. Unzip it. Replace its src/main/resources/fabric.mod.json with the one here,
   delete its example Java files, and copy src/main/java/admincrown/CrownCommandBox.java in.
4. In the unzipped folder run:   gradlew build      (Windows)   or   ./gradlew build
5. Your mod is build/libs/<name>-1.0.0.jar (NOT the one ending in -sources). Put it in mods/
   NEXT TO the Admin Crown 1.4.0 jar.

If the build prints errors about a missing class or method, send me the error text and I'll fix the names.
