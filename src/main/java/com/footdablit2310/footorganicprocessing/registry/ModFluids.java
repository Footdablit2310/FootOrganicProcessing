package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import com.footdablit2310.footlib.easy_register.FootEasyRegisterSystem;
import com.footdablit2310.footlib.easy_register.builders.FERFluidBuilder;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;

public final class ModFluids {

    private static final FootEasyRegisterSystem FER = FootOrganicProcessing.FER;

    // ============================================================
    // SYNGAS
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> SYNGAS =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("syngas")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(-100)
                    .viscosity(1)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.SYNGAS_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.SYNGAS_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    // ============================================================
    // BIO OIL
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> BIO_OIL =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("bio_oil")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(900)
                    .viscosity(1500)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.BIO_OIL_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.BIO_OIL_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    // ============================================================
    // AROMATICS
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> AROMATICS =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("aromatics")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(800)
                    .viscosity(900)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.AROMATICS_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.AROMATICS_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    // ============================================================
    // LIGHT HYDROCARBONS
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> LIGHT_HC =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("light_hydrocarbons")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(-50)
                    .viscosity(5)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.LIGHT_HC_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.LIGHT_HC_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    // ============================================================
    // HYDROCARBONS
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> HYDROCARBONS =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("hydrocarbons")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(700)
                    .viscosity(600)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.HYDROCARBONS_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.HYDROCARBONS_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    // ============================================================
    // CRACKED GAS
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> CRACKED_GAS =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("cracked_gas")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(-80)
                    .viscosity(3)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.CRACKED_GAS_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.CRACKED_GAS_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    // ============================================================
    // TAR
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> TAR =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("tar")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(1200)
                    .viscosity(4000)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.TAR_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.TAR_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    // ============================================================
    // METHANOL
    // ============================================================
    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> METHANOL =
        FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("methanol")
            .type(() -> new FluidType(FluidType.Properties.create()
                    .density(790)
                    .viscosity(400)))
            .source(() -> new BaseFlowingFluid.Source(ModFluidProperties.METHANOL_PROPS))
            .flowing(() -> new BaseFlowingFluid.Flowing(ModFluidProperties.METHANOL_PROPS))
            .bucketItem()
            .setFluidBlock()
            .register();

    private ModFluids() {}
}
