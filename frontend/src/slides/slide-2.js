window.slideDataMap.set(2, `
  <div class="w-[1440px] h-[810px] slide-bg flex flex-col relative overflow-hidden">
    <!-- Header -->
    <div class="h-[120px] flex items-center px-16 border-b-2 border-primary">
      <h1 class="text-[48px] font-bold font-title text-primary">目录</h1>
    </div>
    
    <!-- Content -->
    <div class="flex-1 flex items-center justify-center px-20">
      <div class="grid grid-cols-2 gap-12 w-full max-w-[1000px]">
        <!-- Chapter 1 -->
        <div class="bg-white rounded-xl shadow-lg p-8 hover:shadow-xl transition-shadow">
          <div class="flex items-center mb-4">
            <div class="w-12 h-12 rounded-full bg-primary flex items-center justify-center text-white text-2xl font-bold mr-4">1</div>
            <h3 class="text-[28px] font-semibold font-title text-neutral">市场规模</h3>
          </div>
          <p class="text-neutral text-lg font-body pl-16">与发展现状</p>
        </div>
        
        <!-- Chapter 2 -->
        <div class="bg-white rounded-xl shadow-lg p-8 hover:shadow-xl transition-shadow">
          <div class="flex items-center mb-4">
            <div class="w-12 h-12 rounded-full bg-accent-1 flex items-center justify-center text-white text-2xl font-bold mr-4">2</div>
            <h3 class="text-[28px] font-semibold font-title text-neutral">消费群体</h3>
          </div>
          <p class="text-neutral text-lg font-body pl-16">与行为特征</p>
        </div>
        
        <!-- Chapter 3 -->
        <div class="bg-white rounded-xl shadow-lg p-8 hover:shadow-xl transition-shadow">
          <div class="flex items-center mb-4">
            <div class="w-12 h-12 rounded-full bg-accent-2 flex items-center justify-center text-white text-2xl font-bold mr-4">3</div>
            <h3 class="text-[28px] font-semibold font-title text-neutral">经营模式</h3>
          </div>
          <p class="text-neutral text-lg font-body pl-16">与创新案例</p>
        </div>
        
        <!-- Chapter 4 -->
        <div class="bg-white rounded-xl shadow-lg p-8 hover:shadow-xl transition-shadow">
          <div class="flex items-center mb-4">
            <div class="w-12 h-12 rounded-full bg-gradient-to-r from-primary to-accent-1 flex items-center justify-center text-white text-2xl font-bold mr-4">4</div>
            <h3 class="text-[28px] font-semibold font-title text-neutral">行业趋势</h3>
          </div>
          <p class="text-neutral text-lg font-body pl-16">与未来展望</p>
        </div>
      </div>
    </div>
    
    <!-- Bottom Decorative Bar -->
    <div class="absolute bottom-0 left-0 w-full h-2 bg-gradient-to-r from-primary via-accent-1 to-accent-2"></div>
  </div>
`);
