package me.pepe.ServerClientAPI.GlobalPackets;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import me.pepe.ServerClientAPI.Packet;
import me.pepe.ServerClientAPI.Exceptions.ReadPacketException;
import me.pepe.ServerClientAPI.Exceptions.WritePacketException;

/** Identificador reservado: no desplaza los registros de las aplicaciones existentes. */
public final class PacketGlobalSizeRejected extends Packet {
    public static final int PACKET_ID = -1;
    private final int rejectedPacketID;
    private final long actualBytes;
    private final long limitBytes;
    public PacketGlobalSizeRejected() {
        this(0, 0, 0);
    }
    public PacketGlobalSizeRejected(int rejectedPacketID, long actualBytes, long limitBytes) {
        super(0);
        this.rejectedPacketID = rejectedPacketID;
        this.actualBytes = actualBytes;
        this.limitBytes = limitBytes;
    }
    @Override
    public Packet serialize(ByteArrayInputStream input) throws ReadPacketException {
        if (input.available() != 24) {
            throw new ReadPacketException("Rechazo de tamaño no válido.");
        }
        byte[] bytes = new byte[24];
        input.read(bytes, 0, bytes.length);
        ByteBuffer data = ByteBuffer.wrap(bytes);
        int version = data.getInt();
        int original = data.getInt();
        long actual = data.getLong();
        long limit = data.getLong();
        if (version != 1 || original <= 0 || limit <= 0 || actual <= limit) {
            throw new ReadPacketException("Datos del rechazo de tamaño no válidos.");
        }
        return new PacketGlobalSizeRejected(original, actual, limit);
    }
    @Override
    public ByteArrayOutputStream deserialize(ByteArrayOutputStream output) throws WritePacketException {
        byte[] bytes = ByteBuffer.allocate(24).putInt(1).putInt(rejectedPacketID).putLong(actualBytes).putLong(limitBytes).array();
        output.write(bytes, 0, bytes.length);
        return output;
    }
    public int getRejectedPacketID() {
        return rejectedPacketID;
    }
    public long getActualBytes() {
        return actualBytes;
    }
    public long getLimitBytes() {
        return limitBytes;
    }
}
