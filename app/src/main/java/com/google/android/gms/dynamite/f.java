package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class f implements DynamiteModule.b {
    f() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0071b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0071b c0071b = new DynamiteModule.b.C0071b();
        int a = aVar.a(context, str, false);
        c0071b.b = a;
        c0071b.c = a != 0 ? 1 : 0;
        return c0071b;
    }
}
