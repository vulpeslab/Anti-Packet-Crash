/*
 * Copyright (c) 2026 VulpesLab
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3.
 */
package com.vulpeslab.antipacketcrash.mixin;

import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import net.minecraft.network.PacketBundlePacker;
import net.minecraft.network.protocol.BundlerInfo;
import net.minecraft.network.protocol.Packet;

@Mixin(PacketBundlePacker.class)
public class PacketBundlePackerMixin
{
	@Shadow
	@Nullable
	private BundlerInfo.Bundler currentBundler;

	@Redirect(
		method = "decode(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;Ljava/util/List;)V",
		at = @At(value = "INVOKE",
			target = "Lnet/minecraft/network/protocol/BundlerInfo$Bundler;addPacket(Lnet/minecraft/network/protocol/Packet;)Lnet/minecraft/network/protocol/Packet;"))
	private Packet<?> redirectAddPacket(BundlerInfo.Bundler bundler,
		Packet<?> packet)
	{
		try
		{
			return bundler.addPacket(packet);

		}catch(IllegalStateException e)
		{
			if(e.getMessage() != null
				&& e.getMessage().contains("Too many packets in a bundle"))
			{
				// The server sent more than 4096 packets in a single bundle.
				// Reset the bundler to avoid disconnecting.
				currentBundler = null;
				return null;
			}
			throw e;
		}
	}
}
