package net.metaquotes.channels;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import defpackage.c12;
import defpackage.p12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatDownloadButtonNew extends FrameLayout {
    private FrameLayout m;
    private CircularProgressIndicator n;
    private ImageView o;
    private ImageView p;

    public ChatDownloadButtonNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    private void b(Context context) {
        View.inflate(context, p12.i0, this);
        this.m = (FrameLayout) findViewById(c12.O0);
        this.n = (CircularProgressIndicator) findViewById(c12.f3);
        this.o = (ImageView) findViewById(c12.P3);
        this.p = (ImageView) findViewById(c12.Q3);
        a();
    }

    public void a() {
        this.m.setVisibility(8);
    }

    public void setState(a aVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.n.setProgress(aVar.b, true);
        } else {
            this.n.setProgress(aVar.b);
        }
        int ordinal = aVar.a.ordinal();
        if (ordinal == 0) {
            this.m.setVisibility(0);
            this.o.setVisibility(0);
            this.n.setVisibility(8);
            this.p.setVisibility(8);
            return;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                return;
            }
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            this.n.setVisibility(0);
            this.p.setVisibility(0);
            this.o.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private EnumC0125a a;
        private int b;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.channels.ChatDownloadButtonNew$a$a, reason: collision with other inner class name */
        public enum EnumC0125a {
            NOT_DOWNLOADED,
            PROGRESS,
            DOWNLOADED
        }

        public a(EnumC0125a enumC0125a) {
            this.a = enumC0125a;
            this.b = 0;
        }

        public static a c() {
            return new a(EnumC0125a.DOWNLOADED);
        }

        public static a d() {
            return new a(EnumC0125a.NOT_DOWNLOADED);
        }

        public static a e(int i) {
            return new a(EnumC0125a.PROGRESS, i);
        }

        public String toString() {
            return "DownloadState{state=" + this.a + ", progress=" + this.b + '}';
        }

        public a(EnumC0125a enumC0125a, int i) {
            this.a = enumC0125a;
            this.b = i;
        }
    }

    public ChatDownloadButtonNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(context);
    }
}
