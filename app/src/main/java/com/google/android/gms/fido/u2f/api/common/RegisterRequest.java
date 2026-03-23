package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class RegisterRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RegisterRequest> CREATOR = new g();
    private final int m;
    private final ProtocolVersion n;
    private final byte[] o;
    private final String p;

    RegisterRequest(int i, String str, byte[] bArr, String str2) {
        this.m = i;
        try {
            this.n = ProtocolVersion.a(str);
            this.o = bArr;
            this.p = str2;
        } catch (ProtocolVersion.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public String c0() {
        return this.p;
    }

    public byte[] d0() {
        return this.o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) obj;
        if (!Arrays.equals(this.o, registerRequest.o) || this.n != registerRequest.n) {
            return false;
        }
        String str = this.p;
        if (str == null) {
            if (registerRequest.p != null) {
                return false;
            }
        } else if (!str.equals(registerRequest.p)) {
            return false;
        }
        return true;
    }

    public int g0() {
        return this.m;
    }

    public int hashCode() {
        int hashCode = ((Arrays.hashCode(this.o) + 31) * 31) + this.n.hashCode();
        String str = this.p;
        return (hashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, g0());
        z72.t(parcel, 2, this.n.toString(), false);
        z72.f(parcel, 3, d0(), false);
        z72.t(parcel, 4, c0(), false);
        z72.b(parcel, a);
    }
}
