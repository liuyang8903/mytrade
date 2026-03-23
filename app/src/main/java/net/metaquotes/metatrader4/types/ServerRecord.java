package net.metaquotes.metatrader4.types;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ServerRecord implements Parcelable {
    public static final Parcelable.Creator<ServerRecord> CREATOR = new a();
    public final byte[] hash;
    public final String m;
    public final String n;
    public final String o;
    public final long p;
    public final byte q;
    public final int r;
    public final String s;
    private final boolean t;
    private final boolean u;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServerRecord createFromParcel(Parcel parcel) {
            ServerRecord serverRecord = new ServerRecord(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readByte(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readByte() != 0, parcel.readByte() != 0);
            parcel.readByteArray(serverRecord.hash);
            return serverRecord;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ServerRecord[] newArray(int i) {
            return new ServerRecord[i];
        }
    }

    public boolean a() {
        return this.t;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeByte(this.q);
        parcel.writeInt(this.r);
        parcel.writeLong(this.p);
        parcel.writeString(this.s);
        parcel.writeByte(this.t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeByteArray(this.hash);
    }

    private ServerRecord(String str, String str2, String str3, byte b, int i, long j, String str4, boolean z, boolean z2) {
        this.hash = new byte[16];
        this.m = str;
        this.n = str2;
        this.o = str3;
        this.p = j;
        this.r = i;
        this.q = b;
        this.s = str4;
        this.t = z;
        this.u = z2;
    }
}
