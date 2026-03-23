package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mr1 {
    private final Context a;
    private final n31 b;

    public mr1(Context context, n31 n31Var) {
        this.a = context;
        this.b = n31Var;
    }

    public boolean a(File file) {
        if (file == null) {
            this.b.a("Terminal", "unable to open file");
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        String name = file.getName();
        try {
            String a = cg1.a(file);
            Uri a2 = qv2.a(file, this.a);
            if (a2 != null) {
                intent.putExtra("android.intent.extra.STREAM", a2);
                intent.setType(a);
                intent.setDataAndType(a2, a);
                intent.addFlags(1);
                this.a.startActivity(intent);
                return true;
            }
            this.b.a("Terminal", "unable to download attachment[" + name + "]");
            return false;
        } catch (ActivityNotFoundException unused) {
            this.b.a("Terminal", "no application to view attachment[" + name + "]");
            return false;
        }
    }
}
