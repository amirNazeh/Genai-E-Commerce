(global as any).window = {
  navigator: { userAgent: 'node.js' },
  location: {},
  addEventListener: () => {},
  removeEventListener: () => {},
  getComputedStyle: () => ({})
};

(global as any).navigator = {
  userAgent: 'node.js',
  language: 'en-US',
  languages: ['en-US', 'en'],
  platform: 'Node.js'
};


(global as any).document = {
  createElement: () => ({
    style: {},
    setAttribute: () => {},
    getAttribute: () => null,
    appendChild: () => {},
    addEventListener: () => {},
    removeEventListener: () => {},
    cloneNode: () => ({}),
  }),
  createElementNS: () => ({}),
  createTextNode: () => ({}),
  createComment: () => ({}),
  createDocumentFragment: () => ({
    appendChild: () => {}
  }),
  getElementById: () => null,
  querySelector: () => null,
  querySelectorAll: () => [],
  body: {
    appendChild: () => {}
  },
  head: {
    appendChild: () => {}
  },
  documentElement: {
    style: {}
  },
  addEventListener: () => {},
  removeEventListener: () => {}
};

(global as any).localStorage = {
  getItem: () => null,
  setItem: () => {},
  removeItem: () => {},
  clear: () => {}
};