package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import defpackage.mf3;
import defpackage.sp1;
import defpackage.wc3;
import defpackage.z72;
import defpackage.zc3;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class RegisterResponseData extends ResponseData {
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new i();
    private final byte[] m;
    private final ProtocolVersion n;
    private final String o;

    RegisterResponseData(byte[] bArr, String str, String str2) {
        this.m = bArr;
        try {
            this.n = ProtocolVersion.a(str);
            this.o = str2;
        } catch (ProtocolVersion.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public String c0() {
        return this.o;
    }

    public byte[] d0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return sp1.a(this.n, registerResponseData.n) && Arrays.equals(this.m, registerResponseData.m) && sp1.a(this.o, registerResponseData.o);
    }

    public int hashCode() {
        return sp1.b(this.n, Integer.valueOf(Arrays.hashCode(this.m)), this.o);
    }

    public String toString() {
        wc3 a = zc3.a(this);
        a.b("protocolVersion", this.n);
        mf3 c = mf3.c();
        byte[] bArr = this.m;
        a.b("registerData", c.d(bArr, 0, bArr.length));
        String str = this.o;
        if (str != null) {
            a.b("clientDataString", str);
        }
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.f(parcel, 2, d0(), false);
        z72.t(parcel, 3, this.n.toString(), false);
        z72.t(parcel, 4, c0(), false);
        z72.b(parcel, a);
    }
}
