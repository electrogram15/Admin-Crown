package admincrown;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.component.CustomData;

/**
 * /crown <any command>   (no leading slash)
 * Runs the command with full owner permissions while the player WEARS the Admin Crown,
 * even in a no-cheats world. Works for modded commands too.
 *
 * NOTE: written without being able to compile against 26.3. Class and method names in the
 * net.minecraft.* imports may need small fixes (your IDE will underline them).
 */
public class CrownCommandBox implements ModInitializer {
    static boolean wearingCrown(CommandSourceStack src) {
        if (!(src.getEntity() instanceof ServerPlayer p)) return false;
        CustomData data = p.getItemBySlot(EquipmentSlot.HEAD).get(DataComponents.CUSTOM_DATA);
          return data != null && data.copyTag().get("admin_crown") != null;
    }

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, env) ->
            dispatcher.register(Commands.literal("crown")
                // anyone can type it, but it only works while the crown is on
                .then(Commands.argument("command", StringArgumentType.greedyString())
                    .executes(ctx -> {
                        CommandSourceStack src = ctx.getSource();
                        if (!wearingCrown(src)) {
                            src.sendFailure(Component.literal("Put on the Admin Crown first."));
                            return 0;
                        }
                        String cmd = StringArgumentType.getString(ctx, "command");
                        if (cmd.startsWith("/")) cmd = cmd.substring(1);
                        CommandSourceStack boosted = src.withPermission(LevelBasedPermissionSet.OWNER).withSuppressedOutput();
                        src.getServer().getCommands().performPrefixedCommand(boosted, cmd);
                        return 1;
                    }))));
    }
}
