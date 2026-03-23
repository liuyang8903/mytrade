package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class h implements DynamiteModule.b {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0071b a(Context context, String str, DynamiteModule.b.a aVar) {
        int a;
        DynamiteModule.b.C0071b c0071b = new DynamiteModule.b.C0071b();
        int b = aVar.b(context, str);
        c0071b.a = b;
        int i = 1;
        int i2 = 0;
        if (b != 0) {
            a = aVar.a(context, str, false);
            c0071b.b = a;
        } else {
            a = aVar.a(context, str, true);
            c0071b.b = a;
        }
        int i3 = c0071b.a;
        if (i3 != 0) {
            i2 = i3;
        } else if (a == 0) {
            i = 0;
            c0071b.c = i;
            return c0071b;
        }
        if (i2 >= a) {
            i = -1;
        }
        c0071b.c = i;
        return c0071b;
    }
}
