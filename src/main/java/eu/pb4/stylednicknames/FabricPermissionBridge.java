package eu.pb4.stylednicknames;
import net.fabricmc.fabric.api.permission.v1.PermissionContextOwner;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.fabricmc.fabric.api.util.TriState;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.world.entity.player.Player;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

public class FabricPermissionBridge {
    public static boolean checkPermission(PermissionContextOwner player, Identifier permission, PermissionLevel level) {
       return player.checkPermission(permission, level);
    }

    public static boolean checkPermission(PermissionContextOwner player, Identifier permission, boolean defaultValue) {
        return player.checkPermission(permission, defaultValue);

    }
    public static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return PermissionPredicates.require(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, boolean def) {
        return PermissionPredicates.require(permission, def);
    }

    public static Predicate<CommandSourceStack> requireMaybeAdmin(Identifier permission, BooleanSupplier supplier) {
        return PermissionPredicates.custom(ctx -> ctx.checkPermission(permission, supplier.getAsBoolean() ? PermissionLevel.ALL : PermissionLevel.ADMINS), false);
    }
}