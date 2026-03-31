package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.g72;
import defpackage.k61;
import defpackage.m30;
import defpackage.qc0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class Timestamp implements Comparable<Timestamp>, Parcelable {
    private final long m;
    private final int n;
    public static final b o = new b(null);
    public static final Parcelable.Creator<Timestamp> CREATOR = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timestamp createFromParcel(Parcel parcel) {
            k61.e(parcel, "source");
            return new Timestamp(parcel.readLong(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timestamp[] newArray(int i) {
            return new Timestamp[i];
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(long j, int i) {
            if (i < 0 || i >= 1000000000) {
                throw new IllegalArgumentException(("Timestamp nanoseconds out of range: " + i).toString());
            }
            if (-62135596800L > j || j >= 253402300800L) {
                throw new IllegalArgumentException(("Timestamp seconds out of range: " + j).toString());
            }
        }

        private b() {
        }
    }

    public Timestamp(long j, int i) {
        o.b(j, i);
        this.m = j;
        this.n = i;
    }

    @Override // java.lang.Comparable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(Timestamp timestamp) {
        k61.e(timestamp, "other");
        return m30.b(this, timestamp, new g72() { // from class: com.google.firebase.Timestamp.c
            @Override // defpackage.g91
            public Object get(Object obj) {
                return Long.valueOf(((Timestamp) obj).f());
            }
        }, new g72() { // from class: com.google.firebase.Timestamp.d
            @Override // defpackage.g91
            public Object get(Object obj) {
                return Integer.valueOf(((Timestamp) obj).e());
            }
        });
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int e() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Timestamp) && compareTo((Timestamp) obj) == 0;
        }
        return true;
    }

    public final long f() {
        return this.m;
    }

    public int hashCode() {
        long j = this.m;
        return (((((int) j) * 1369) + ((int) (j >> 32))) * 37) + this.n;
    }

    public String toString() {
        return "Timestamp(seconds=" + this.m + ", nanoseconds=" + this.n + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        k61.e(parcel, "dest");
        parcel.writeLong(this.m);
        parcel.writeInt(this.n);
    }
}
