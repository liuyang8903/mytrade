package net.metaquotes.metatrader4.types;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServerRecord createFromParcel(Parcel parcel) {
            boolean z;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            byte readByte = parcel.readByte();
            int readInt = parcel.readInt();
            long readLong = parcel.readLong();
            String readString4 = parcel.readString();
            boolean z2 = false;
            if (parcel.readByte() != 0) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
            ServerRecord serverRecord = new ServerRecord(readString, readString2, readString3, readByte, readInt, readLong, readString4, z2, parcel.readByte() == 0 ? z : true);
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
