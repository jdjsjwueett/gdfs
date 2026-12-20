int row = 0;
            for (Mod m : Mods.ALL) {
                addDrawableChild(ButtonWidget.builder(label(m.name, m.isEnabled()), b -> {
                    m.toggle();
                    clearAndInit();
                }).dimensions(left, top + row * step, 150, 20).build());
                row++;
            }

            AuraPlus aura = Mods.AURA;
            int r = 0;

            addDrawableChild(ButtonWidget.builder(Text.literal("Aura range: " + aura.range), b -> {
                int idx = 0;
                for (int i = 0; i < RANGES.length; i++) {
                    if (RANGES[i] == aura.range) idx = i;
                }
                aura.range = RANGES[(idx + 1) % RANGES.length];
                clearAndInit();
            }).dimensions(right, top + r++ * step, 150, 20).build());

            addDrawableChild(ButtonWidget.builder(label("Aura: players", aura.players), b -> {
                aura.players = !aura.players;
                clearAndInit();
            }).dimensions(right, top + r++ * step, 150, 20).build());

            addDrawableChild(ButtonWidget.builder(label("Aura: mobs", aura.mobs), b -> {
                aura.mobs = !aura.mobs;
                clearAndInit();
            }).dimensions(right, top + r++ * step, 150, 20).build());

            addDrawableChild(ButtonWidget.builder(label("Aura: rotate", aura.rotate), b -> {
                aura.rotate = !aura.rotate;
                clearAndInit();
            }).dimensions(right, top + r++ * step, 150, 20).build());

            addDrawableChild(ButtonWidget.builder(label("Aura: line of sight", aura.requireSight), b -> {
                aura.requireSight = !aura.requireSight;
                clearAndInit();
            }).dimensions(right, top + r * step, 150, 20).build());

            addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
                .dimensions(width / 2 - 50, top + 6 * step, 100, 20).build());
        }

        private static Text label(String name, boolean on) {
            return Text.literal(name + ": " + (on ? "ON" : "OFF"));
        }

        @Override
        public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
            super.render(ctx, mouseX, mouseY, delta);
            ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 90, 0xFFFFFFFF);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}
