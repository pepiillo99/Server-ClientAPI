package me.pepe.ServerClientAPI.Exceptions;

import java.io.IOException;

/** Rechazo definitivo de tamaño, sin contenido ni credenciales del paquete. */
public final class PacketSizeException extends IOException {
    private static final long serialVersionUID = 1L;
    private final int packetID;
    private final long actualBytes;
    private final long limitBytes;
    private final boolean remote;
    public PacketSizeException(int packetID, long actualBytes, long limitBytes, boolean remote) {
        super("PACKET_TOO_LARGE: " + (remote ? "el otro extremo no pudo enviar" : "no se pudo enviar") + " el paquete " + packetID + " (" + actualBytes + " bytes; límite " + limitBytes + " bytes).");
        this.packetID = packetID;
        this.actualBytes = actualBytes;
        this.limitBytes = limitBytes;
        this.remote = remote;
    }
    public int getPacketID() {
        return packetID;
    }
    public long getActualBytes() {
        return actualBytes;
    }
    public long getLimitBytes() {
        return limitBytes;
    }
    public boolean isRemote() {
        return remote;
    }
}
