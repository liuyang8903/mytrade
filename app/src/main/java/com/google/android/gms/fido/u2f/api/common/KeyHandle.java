package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.zb;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class KeyHandle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<KeyHandle> CREATOR = new e();
    private final int m;
    private final byte[] n;
    private final ProtocolVersion o;
    private final List p;

    KeyHandle(int i, byte[] bArr, String str, List list) {
        this.m = i;
        this.n = bArr;
        try {
            this.o = ProtocolVersion.d(str);
            this.p = list;
        } catch (ProtocolVersion.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public boolean equals(Object obj) {
        List list;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyHandle)) {
            return false;
        }
        KeyHandle keyHandle = (KeyHandle) obj;
        if (!Arrays.equals(this.n, keyHandle.n) || !this.o.equals(keyHandle.o)) {
            return false;
        }
        List list2 = this.p;
        if (list2 == null && keyHandle.p == null) {
            return true;
        }
        return list2 != null && (list = keyHandle.p) != null && list2.containsAll(list) && keyHandle.p.containsAll(this.p);
    }

    public int hashCode() {
        return rx1.b(Integer.valueOf(Arrays.hashCode(this.n)), this.o, this.p);
    }

    public byte[] m0() {
        return this.n;
    }

    public ProtocolVersion n0() {
        return this.o;
    }

    public List o0() {
        return this.p;
    }

    public int p0() {
        return this.m;
    }

    public String toString() {
        List list = this.p;
        return String.format("{keyHandle: %s, version: %s, transports: %s}", zb.a(this.n), this.o, list == null ? "null" : list.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, p0());
        pi2.f(parcel, 2, m0(), false);
        pi2.t(parcel, 3, this.o.toString(), false);
        pi2.x(parcel, 4, o0(), false);
        pi2.b(parcel, a);
    }
}
